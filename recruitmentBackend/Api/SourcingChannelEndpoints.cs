
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class SourcingChannelEndpoints
{
    public static IEndpointRouteBuilder MapSourcingChannelEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/sourcingChannel").WithTags("SourcingChannels");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignOrganization", AssignOrganization);
        group.MapPut("/unassignOrganization", UnassignOrganization);

        group.MapPut("/addToJobPostings", AddToJobPostings);
        group.MapPut("/removeFromJobPostings", RemoveFromJobPostings);


        return app;
    }

    private static async Task<IResult> Create(
        SourcingChannelRequest request,
        ISourcingChannelService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToSourcingChannel(request);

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
        SourcingChannelRequest request,
        ISourcingChannelService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToSourcingChannel(request);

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
        ISourcingChannelService service,
        CancellationToken cancellationToken)
    {

        var sourcingChannel = await service.Get(identifier, cancellationToken);
        return sourcingChannel is null ? Results.NotFound() : Results.Ok(sourcingChannel);
    }


    private static async Task<IResult> GetAll(
        ISourcingChannelService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(SourcingChannelResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        ISourcingChannelService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignOrganization(
        AssociationRequest request,
        ISourcingChannelService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignOrganization(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignOrganization(
    AssociationRequest request,
    ISourcingChannelService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignOrganization(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static async Task<IResult> AddToJobPostings(
        MultipleAssociationRequest request,
        ISourcingChannelService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToJobPostings(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromJobPostings(
        MultipleAssociationRequest request,
        ISourcingChannelService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromJobPostings(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static SourcingChannel mapRequestToSourcingChannel(SourcingChannelRequest request)
    {
        var model = new SourcingChannel
        {
            Id = request.Id,
            Name = request.Name,
            ChannelType = request.ChannelType,
        };
        return model;
    }

}
