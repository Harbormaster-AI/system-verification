
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class CommunicationEndpoints
{
    public static IEndpointRouteBuilder MapCommunicationEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/communication").WithTags("Communications");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignApplication", AssignApplication);
        group.MapPut("/unassignApplication", UnassignApplication);
        group.MapPut("/assignSenderRecruiter", AssignSenderRecruiter);
        group.MapPut("/unassignSenderRecruiter", UnassignSenderRecruiter);
        group.MapPut("/assignRecipientCandidate", AssignRecipientCandidate);
        group.MapPut("/unassignRecipientCandidate", UnassignRecipientCandidate);


        return app;
    }

    private static async Task<IResult> Create(
        CommunicationRequest request,
        ICommunicationService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToCommunication(request);

        try
        {
            await service.Create(model, cancellationToken);
        }
        catch (InvalidOperationException ex)
        {
            return Results.BadRequest(new { error = ex.Message });
        }

        return Results.NoContent();
    }

    private static async Task<IResult> Update(
        CommunicationRequest request,
        ICommunicationService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToCommunication(request);

        try
        {
            var updated = await service.Update(model, cancellationToken);
            return updated ? Results.NoContent() : Results.NotFound();
        }
        catch (InvalidOperationException ex)
        {
            return Results.BadRequest(new { error = ex.Message });
        }
    }


    private static async Task<IResult> Get(
        IdentifierRequest identifier,
        ICommunicationService service,
        CancellationToken cancellationToken)
    {

        var communication = await service.Get(identifier, cancellationToken);
        return communication is null ? Results.NotFound() : Results.Ok(communication);
    }


    private static async Task<IResult> GetAll(
        ICommunicationService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(CommunicationResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        ICommunicationService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignApplication(
        AssociationRequest request,
        ICommunicationService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignApplication(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignApplication(
    AssociationRequest request,
    ICommunicationService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignApplication(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignSenderRecruiter(
        AssociationRequest request,
        ICommunicationService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignSenderRecruiter(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignSenderRecruiter(
    AssociationRequest request,
    ICommunicationService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignSenderRecruiter(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignRecipientCandidate(
        AssociationRequest request,
        ICommunicationService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignRecipientCandidate(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignRecipientCandidate(
    AssociationRequest request,
    ICommunicationService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignRecipientCandidate(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static Communication mapRequestToCommunication(CommunicationRequest request)
    {
        var model = new Communication
        {
            Id = request.Id,
            Subject = request.Subject,
            Message = request.Message,
            SentAt = request.SentAt,
            Channel = request.Channel,
            Direction = request.Direction,
        };
        return model;
    }

}
