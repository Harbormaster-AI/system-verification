
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class OfferApprovalEndpoints
{
    public static IEndpointRouteBuilder MapOfferApprovalEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/offerApproval").WithTags("OfferApprovals");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignOffer", AssignOffer);
        group.MapPut("/unassignOffer", UnassignOffer);
        group.MapPut("/assignApprover", AssignApprover);
        group.MapPut("/unassignApprover", UnassignApprover);


        return app;
    }

    private static async Task<IResult> Create(
        OfferApprovalRequest request,
        IOfferApprovalService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToOfferApproval(request);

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
        OfferApprovalRequest request,
        IOfferApprovalService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToOfferApproval(request);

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
        IOfferApprovalService service,
        CancellationToken cancellationToken)
    {

        var offerApproval = await service.Get(identifier, cancellationToken);
        return offerApproval is null ? Results.NotFound() : Results.Ok(offerApproval);
    }


    private static async Task<IResult> GetAll(
        IOfferApprovalService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(OfferApprovalResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IOfferApprovalService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignOffer(
        AssociationRequest request,
        IOfferApprovalService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignOffer(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignOffer(
    AssociationRequest request,
    IOfferApprovalService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignOffer(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignApprover(
        AssociationRequest request,
        IOfferApprovalService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignApprover(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignApprover(
    AssociationRequest request,
    IOfferApprovalService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignApprover(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static OfferApproval mapRequestToOfferApproval(OfferApprovalRequest request)
    {
        var model = new OfferApproval
        {
            Id = request.Id,
            DecidedAt = request.DecidedAt,
            Status = request.Status,
        };
        return model;
    }

}
